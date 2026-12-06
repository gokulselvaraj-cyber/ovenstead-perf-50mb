export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface PayRun {
  id: string;
  status: string;
  createdAt: string;
  region?: string;
  expiryDate: string;
  externalId: string;
  feeAmount?: number;
  updatedAt: string;
  productCode: string;
  approvedBy?: string;
  reasonCode: string;
  accountId: string;
  effectiveDate?: string;
  score: number;
  priority: number;
  limitAmount?: number;
  reference: string;
  branchCode: string;
  channel?: string;
  ratePercent: number;
  amount: number;
  currency?: string;
  customerId: string;
  dueDate: string;
  term?: number;
  attempts: number;
  note: string;
  riskBand?: string;
  active: boolean;
}
