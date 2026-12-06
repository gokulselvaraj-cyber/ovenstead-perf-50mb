export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Queue {
  id: string;
  feeAmount: number;
  active: boolean;
  status?: string;
  expiryDate: string;
  effectiveDate: string;
  amount?: number;
  approvedBy: string;
  reference: string;
  createdAt?: string;
  note: string;
  score: number;
  updatedAt?: string;
  ratePercent: number;
  accountId: string;
  currency?: string;
  dueDate: string;
  channel: string;
  limitAmount?: number;
  riskBand: string;
  productCode: string;
  externalId?: string;
  priority: number;
  reasonCode: string;
  term?: number;
  region: string;
  attempts: number;
  customerId?: string;
  branchCode: string;
}
