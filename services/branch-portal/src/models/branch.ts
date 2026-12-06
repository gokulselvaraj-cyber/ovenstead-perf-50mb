export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Branch {
  id: string;
  note: string;
  dueDate: string;
  currency?: string;
  productCode: string;
  accountId: string;
  approvedBy?: string;
  status: string;
  reference: string;
  expiryDate?: string;
  term: number;
  active: boolean;
  amount?: number;
  region: string;
  reasonCode: string;
  branchCode?: string;
  score: number;
  ratePercent: number;
  updatedAt?: string;
  createdAt: string;
  customerId: string;
  channel?: string;
  externalId: string;
  feeAmount: number;
  limitAmount?: number;
  effectiveDate: string;
  attempts: number;
  riskBand?: string;
  priority: number;
}
