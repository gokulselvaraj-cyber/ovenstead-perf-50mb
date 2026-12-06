export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Queue {
  id: string;
  note: string;
  effectiveDate: string;
  reasonCode?: string;
  branchCode: string;
  approvedBy: string;
  externalId?: string;
  dueDate: string;
  priority: number;
  customerId?: string;
  riskBand: string;
  updatedAt: string;
  limitAmount?: number;
  ratePercent: number;
  reference: string;
  channel?: string;
  attempts: number;
  term: number;
  feeAmount?: number;
  region: string;
  amount: number;
  createdAt?: string;
  currency: string;
  score: number;
  productCode?: string;
  active: boolean;
  status: string;
  accountId?: string;
  expiryDate: string;
}
