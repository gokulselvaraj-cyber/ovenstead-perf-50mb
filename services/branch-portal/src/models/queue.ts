export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Queue {
  id: string;
  createdAt: string;
  region: string;
  customerId?: string;
  expiryDate: string;
  active: boolean;
  externalId?: string;
  reference: string;
  note: string;
  score?: number;
  limitAmount: number;
  accountId: string;
  riskBand?: string;
  updatedAt: string;
  feeAmount: number;
  channel?: string;
  priority: number;
  productCode: string;
  status?: string;
  attempts: number;
  currency: string;
  branchCode?: string;
  term: number;
  amount: number;
  dueDate?: string;
  ratePercent: number;
  reasonCode: string;
  approvedBy?: string;
  effectiveDate: string;
}
