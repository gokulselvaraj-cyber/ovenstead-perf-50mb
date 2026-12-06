export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Extract {
  id: string;
  reasonCode: string;
  reference: string;
  ratePercent?: number;
  customerId: string;
  channel: string;
  feeAmount?: number;
  branchCode: string;
  note: string;
  active?: boolean;
  updatedAt: string;
  externalId: string;
  riskBand?: string;
  score: number;
  accountId: string;
  productCode?: string;
  currency: string;
  priority: number;
  term?: number;
  attempts: number;
  effectiveDate: string;
  region?: string;
  amount: number;
  status: string;
  limitAmount?: number;
  createdAt: string;
  expiryDate: string;
  approvedBy?: string;
  dueDate: string;
}
